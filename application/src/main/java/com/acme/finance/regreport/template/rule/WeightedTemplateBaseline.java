package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.text.Text;

/** A weighted template baseline. Its code is unique within a tenant. */
public final class WeightedTemplateBaseline {
    private final String code;
    private String label;
    private final String name;
    private final int attempts;
    private String locale;
    private int createdAt;
    private final double floorValue;
    private final String ledgerCode;
    private WeightedTemplateBaselineStatus status;

    public WeightedTemplateBaseline(
            String code,
            String label,
            String name,
            int attempts,
            String locale,
            int createdAt,
            double floorValue,
            String ledgerCode,
            WeightedTemplateBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.attempts = attempts;
        this.locale = locale;
        this.createdAt = createdAt;
        this.floorValue = floorValue;
        this.ledgerCode = ledgerCode;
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

    public String getName() {
        return name;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public WeightedTemplateBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedTemplateBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedTemplateBaselineStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == WeightedTemplateBaselineStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == WeightedTemplateBaselineStatus.COMPLETED || next == WeightedTemplateBaselineStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedTemplateBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted template baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted template baseline", code);
    }

    public double adjustedLoad() {
        return Math.round((floorValue + (double) attempts) * 100.0) / 100.0;
    }

    public WeightedTemplateBaseline copy() {
        return new WeightedTemplateBaseline(
                code,
                label,
                name,
                attempts,
                locale,
                createdAt,
                floorValue,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
