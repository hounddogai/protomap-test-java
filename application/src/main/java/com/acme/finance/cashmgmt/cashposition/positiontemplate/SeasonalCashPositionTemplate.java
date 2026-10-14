package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import com.acme.finance.kit.text.Text;

/** One seasonal cash position template, with what the planners need to act on it. */
public final class SeasonalCashPositionTemplate {
    private final String code;
    private String label;
    private final int priority;
    private String externalRef;
    private String currency;
    private final int windowDays;
    private int updatedAt;
    private SeasonalCashPositionTemplateStatus status;

    public SeasonalCashPositionTemplate(
            String code,
            String label,
            int priority,
            String externalRef,
            String currency,
            int windowDays,
            int updatedAt,
            SeasonalCashPositionTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.externalRef = externalRef;
        this.currency = currency;
        this.windowDays = windowDays;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getPriority() {
        return priority;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public SeasonalCashPositionTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalCashPositionTemplateStatus status) {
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

    public boolean canMoveTo(SeasonalCashPositionTemplateStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SeasonalCashPositionTemplateStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == SeasonalCashPositionTemplateStatus.REJECTED || next == SeasonalCashPositionTemplateStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == SeasonalCashPositionTemplateStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(SeasonalCashPositionTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal cash position template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedValue() {
        return Math.round(((double) priority - (double) windowDays) * 100.0) / 100.0;
    }

    public SeasonalCashPositionTemplate copy() {
        return new SeasonalCashPositionTemplate(
                code,
                label,
                priority,
                externalRef,
                currency,
                windowDays,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
