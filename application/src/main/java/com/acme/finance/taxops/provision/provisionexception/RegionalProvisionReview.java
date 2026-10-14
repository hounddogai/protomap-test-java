package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.text.Text;

/** A regional provision review. Its code is unique within a tenant. */
public final class RegionalProvisionReview {
    private String code;
    private String label;
    private String notes;
    private int version;
    private final String description;
    private final String currency;
    private RegionalProvisionReviewStatus status;

    public RegionalProvisionReview(
            String code,
            String label,
            String notes,
            int version,
            String description,
            String currency,
            RegionalProvisionReviewStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.version = version;
        this.description = description;
        this.currency = currency;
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

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getDescription() {
        return description;
    }

    public String getCurrency() {
        return currency;
    }

    public RegionalProvisionReviewStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalProvisionReviewStatus status) {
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

    public boolean canMoveTo(RegionalProvisionReviewStatus next) {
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
                return next == RegionalProvisionReviewStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == RegionalProvisionReviewStatus.SUSPENDED || next == RegionalProvisionReviewStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == RegionalProvisionReviewStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RegionalProvisionReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional provision review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "regional provision review", code);
    }

    public double measuredValue() {
        return (double) version;
    }

    public RegionalProvisionReview copy() {
        return new RegionalProvisionReview(code, label, notes, version, description, currency, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
