# Report — Observer Pattern (Weather Station)
Author: Akhit Shugyla

## Clean Code Choices
- Single Responsibility Principle
- Descriptive names
- Defensive programming (null checks)
- Constructor injection
- No duplication

## Theoretical Questions (with answers)
1. **Why Observer promotes loose coupling?**
   - Subject only depends on interface, not concrete observers.
2. **Push vs Pull model?**
   - Push sends data in update(); Pull lets observer request data.
3. **When not to use?**
   - When updates are too frequent or performance critical.

## UML
Diagram file: `UML/WeatherObserver.puml`

## Defense Tip
- Explain class roles, show pattern structure, and run example live.