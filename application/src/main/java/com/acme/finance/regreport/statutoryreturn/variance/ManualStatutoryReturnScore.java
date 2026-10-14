package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.text.Text;

/** One manual statutory return score, with what the planners need to act on it. */
public final class ManualStatutoryReturnScore {
    private String code;
    private String label;
    private final double taxRate;
    private String fiscalPeriod;
    private final boolean visible;
    private final int valueDate;
    private final int priority;
    private ManualStatutoryReturnScoreStatus status;

    public ManualStatutoryReturnScore(
            String code,
            String label,
            double taxRate,
            String fiscalPeriod,
            boolean visible,
            int valueDate,
            int priority,
            ManualStatutoryReturnScoreStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.fiscalPeriod = fiscalPeriod;
        this.visible = visible;
        this.valueDate = valueDate;
        this.priority = priority;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getPriority() {
        return priority;
    }

    public ManualStatutoryReturnScoreStatus getStatus() {
        return status;
    }

    public void setStatus(ManualStatutoryReturnScoreStatus status) {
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

    public boolean canMoveTo(ManualStatutoryReturnScoreStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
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
                return next == ManualStatutoryReturnScoreStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ManualStatutoryReturnScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual statutory return score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveTotal() {
        return Math.round(((double) valueDate + taxRate) * 100.0) / 100.0;
    }

    public ManualStatutoryReturnScore copy() {
        return new ManualStatutoryReturnScore(code, label, taxRate, fiscalPeriod, visible, valueDate, priority, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
