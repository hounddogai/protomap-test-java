package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.kit.text.Text;

/** One global deferral group, with what the planners need to act on it. */
public final class GlobalDeferralGroup {
    private String code;
    private final String label;
    private String currency;
    private final String source;
    private int batchSize;
    private final String notes;
    private final boolean visible;
    private final String ownerId;
    private final String contactEmail;
    private double threshold;
    private final String externalRef;
    private GlobalDeferralGroupStatus status;

    public GlobalDeferralGroup(
            String code,
            String label,
            String currency,
            String source,
            int batchSize,
            String notes,
            boolean visible,
            String ownerId,
            String contactEmail,
            double threshold,
            String externalRef,
            GlobalDeferralGroupStatus status) {
        this.code = code;
        this.label = label;
        this.currency = currency;
        this.source = source;
        this.batchSize = batchSize;
        this.notes = notes;
        this.visible = visible;
        this.ownerId = ownerId;
        this.contactEmail = contactEmail;
        this.threshold = threshold;
        this.externalRef = externalRef;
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

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getSource() {
        return source;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getNotes() {
        return notes;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public GlobalDeferralGroupStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalDeferralGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalDeferralGroupStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalDeferralGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global deferral group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedVolume() {
        return Math.round(threshold * (double) batchSize * 100.0) / 100.0;
    }

    public GlobalDeferralGroup copy() {
        return new GlobalDeferralGroup(
                code,
                label,
                currency,
                source,
                batchSize,
                notes,
                visible,
                ownerId,
                contactEmail,
                threshold,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
