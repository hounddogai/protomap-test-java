package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.text.Text;

/** The record of a lease preference and its current status. */
public final class LeasePreference {
    private final String code;
    private String label;
    private final String category;
    private final String timezone;
    private int valueDate;
    private LeasePreferenceStatus status;

    public LeasePreference(
            String code,
            String label,
            String category,
            String timezone,
            int valueDate,
            LeasePreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.category = category;
        this.timezone = timezone;
        this.valueDate = valueDate;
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

    public String getCategory() {
        return category;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public LeasePreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(LeasePreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LeasePreferenceStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == LeasePreferenceStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LeasePreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return (double) valueDate;
    }

    public LeasePreference copy() {
        return new LeasePreference(code, label, category, timezone, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
