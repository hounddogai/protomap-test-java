package com.acme.finance.kit.money;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class MoneyTest {
    @Test
    void splitsWithoutLosingACent() {
        Amount total = Money.of(1001, "usd");
        List<Amount> shares = total.split(3);
        assertEquals(3, shares.size(), "shares");
        assertEquals(334, shares.get(0).units(), "first share");
        assertEquals("USD", total.currency(), "currency");
    }

    @Test
    void refusesToMixCurrencies() {
        Amount euros = Money.of(100, "EUR");
        assertThrows(RuntimeException.class, () -> euros.plus(Money.of(5, "USD")), "adding dollars to euros");
    }
}
