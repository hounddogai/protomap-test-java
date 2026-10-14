package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A legacy liquidity tier as the liquidity team keeps it. */
public final class LegacyLiquidityTier {
    private final String code;
    private final String name;
    private final Map<String, String> attributes;
    private final int bookingDate;
    private final String source;
    private final double budget;
    private final double taxRate;
    private LegacyLiquidityTierStatus status;

    public LegacyLiquidityTier(
            String code,
            String name,
            Map<String, String> attributes,
            int bookingDate,
            String source,
            double budget,
            double taxRate,
            LegacyLiquidityTierStatus status) {
        this.code = code;
        this.name = name;
        this.attributes = attributes;
        this.bookingDate = bookingDate;
        this.source = source;
        this.budget = budget;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getSource() {
        return source;
    }

    public double getBudget() {
        return budget;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public LegacyLiquidityTierStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyLiquidityTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyLiquidityTierStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LegacyLiquidityTierStatus.GRANTED || next == LegacyLiquidityTierStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == LegacyLiquidityTierStatus.REVOKED;
            }
            case REVOKED -> {
                return next == LegacyLiquidityTierStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyLiquidityTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy liquidity tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double effectiveTotal() {
        return Math.round((budget + (double) bookingDate) * 100.0) / 100.0;
    }

    public LegacyLiquidityTier copy() {
        return new LegacyLiquidityTier(code, name, attributes, bookingDate, source, budget, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
