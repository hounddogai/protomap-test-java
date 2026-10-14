package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.text.Text;

/** The record of a covenant cycle and its current status. */
public final class CovenantCycle {
    private String code;
    private final String label;
    private final String fiscalPeriod;
    private String currency;
    private int endsAt;
    private final double minimum;
    private CovenantCycleStatus status;

    public CovenantCycle(
            String code,
            String label,
            String fiscalPeriod,
            String currency,
            int endsAt,
            double minimum,
            CovenantCycleStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.currency = currency;
        this.endsAt = endsAt;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getMinimum() {
        return minimum;
    }

    public CovenantCycleStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantCycleStatus status) {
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

    public boolean canMoveTo(CovenantCycleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CovenantCycleStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CovenantCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedExposure() {
        return Math.round((minimum + (double) endsAt) * 100.0) / 100.0;
    }

    public CovenantCycle copy() {
        return new CovenantCycle(code, label, fiscalPeriod, currency, endsAt, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
