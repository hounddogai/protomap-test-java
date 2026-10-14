package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.text.Text;

/** A manual covenant tier as the covenant team keeps it. */
public final class ManualCovenantTier {
    private final String code;
    private final String name;
    private final double margin;
    private final int valueDate;
    private final double taxRate;
    private ManualCovenantTierStatus status;

    public ManualCovenantTier(
            String code,
            String name,
            double margin,
            int valueDate,
            double taxRate,
            ManualCovenantTierStatus status) {
        this.code = code;
        this.name = name;
        this.margin = margin;
        this.valueDate = valueDate;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getMargin() {
        return margin;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public ManualCovenantTierStatus getStatus() {
        return status;
    }

    public void setStatus(ManualCovenantTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualCovenantTierStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ManualCovenantTierStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualCovenantTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual covenant tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual covenant tier", code);
    }

    public double weightedTotal() {
        return Math.round(taxRate * (double) valueDate * 100.0) / 100.0;
    }

    public ManualCovenantTier copy() {
        return new ManualCovenantTier(code, name, margin, valueDate, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
