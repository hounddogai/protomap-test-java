package com.acme.finance.closeops.journal.tier;

import com.acme.finance.kit.text.Text;

/** A rolling journal agreement as the journal team keeps it. */
public final class RollingJournalAgreement {
    private String code;
    private final String label;
    private int revision;
    private int limit;
    private String contactEmail;
    private double discount;
    private final int attempts;
    private String ownerId;
    private RollingJournalAgreementStatus status;

    public RollingJournalAgreement(
            String code,
            String label,
            int revision,
            int limit,
            String contactEmail,
            double discount,
            int attempts,
            String ownerId,
            RollingJournalAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.limit = limit;
        this.contactEmail = contactEmail;
        this.discount = discount;
        this.attempts = attempts;
        this.ownerId = ownerId;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public RollingJournalAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(RollingJournalAgreementStatus status) {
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

    public boolean canMoveTo(RollingJournalAgreementStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RollingJournalAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling journal agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netVolume() {
        return Math.round(((double) revision + discount) * 100.0) / 100.0;
    }

    public RollingJournalAgreement copy() {
        return new RollingJournalAgreement(
                code,
                label,
                revision,
                limit,
                contactEmail,
                discount,
                attempts,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
