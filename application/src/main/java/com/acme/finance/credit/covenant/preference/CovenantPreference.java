package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.text.Text;

/** A covenant preference as the covenant team keeps it. */
public final class CovenantPreference {
    private final String code;
    private String label;
    private String region;
    private final int durationMinutes;
    private final String contactEmail;
    private final boolean pinned;
    private final int sequence;
    private final String invoiceRef;
    private CovenantPreferenceStatus status;

    public CovenantPreference(
            String code,
            String label,
            String region,
            int durationMinutes,
            String contactEmail,
            boolean pinned,
            int sequence,
            String invoiceRef,
            CovenantPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.region = region;
        this.durationMinutes = durationMinutes;
        this.contactEmail = contactEmail;
        this.pinned = pinned;
        this.sequence = sequence;
        this.invoiceRef = invoiceRef;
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

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getSequence() {
        return sequence;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public CovenantPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantPreferenceStatus status) {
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

    public boolean canMoveTo(CovenantPreferenceStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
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

    public void moveTo(CovenantPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedValue() {
        return Math.round((double) sequence * (double) durationMinutes * 100.0) / 100.0;
    }

    public CovenantPreference copy() {
        return new CovenantPreference(
                code,
                label,
                region,
                durationMinutes,
                contactEmail,
                pinned,
                sequence,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
