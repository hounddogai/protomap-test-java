package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.text.Text;

/** One weighted remeasurement template, with what the planners need to act on it. */
public final class WeightedRemeasurementTemplate {
    private String code;
    private String label;
    private final boolean active;
    private final double ceiling;
    private int valueDate;
    private final String currency;
    private int revision;
    private String locale;
    private final String glAccount;
    private final boolean approved;
    private WeightedRemeasurementTemplateStatus status;

    public WeightedRemeasurementTemplate(
            String code,
            String label,
            boolean active,
            double ceiling,
            int valueDate,
            String currency,
            int revision,
            String locale,
            String glAccount,
            boolean approved,
            WeightedRemeasurementTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.ceiling = ceiling;
        this.valueDate = valueDate;
        this.currency = currency;
        this.revision = revision;
        this.locale = locale;
        this.glAccount = glAccount;
        this.approved = approved;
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

    public boolean isActive() {
        return active;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public String getCurrency() {
        return currency;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public boolean isApproved() {
        return approved;
    }

    public WeightedRemeasurementTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedRemeasurementTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedRemeasurementTemplateStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == WeightedRemeasurementTemplateStatus.ACTIVE || next == WeightedRemeasurementTemplateStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == WeightedRemeasurementTemplateStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedRemeasurementTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted remeasurement template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedTotal() {
        return Math.round((ceiling - (double) valueDate) * 100.0) / 100.0;
    }

    public WeightedRemeasurementTemplate copy() {
        return new WeightedRemeasurementTemplate(
                code,
                label,
                active,
                ceiling,
                valueDate,
                currency,
                revision,
                locale,
                glAccount,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
