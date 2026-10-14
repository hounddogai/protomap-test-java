package com.acme.finance.credit.limitbreach.request;

import com.acme.finance.kit.text.Text;

/** A limit breach request as the limit breach team keeps it. */
public final class LimitBreachRequest {
    private final String code;
    private String label;
    private String externalRef;
    private final String notes;
    private final String contactEmail;
    private final double score;
    private LimitBreachRequestStatus status;

    public LimitBreachRequest(
            String code,
            String label,
            String externalRef,
            String notes,
            String contactEmail,
            double score,
            LimitBreachRequestStatus status) {
        this.code = code;
        this.label = label;
        this.externalRef = externalRef;
        this.notes = notes;
        this.contactEmail = contactEmail;
        this.score = score;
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

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getNotes() {
        return notes;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getScore() {
        return score;
    }

    public LimitBreachRequestStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachRequestStatus status) {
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

    public boolean canMoveTo(LimitBreachRequestStatus next) {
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
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == LimitBreachRequestStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "limit breach request", code);
    }

    public double measuredValue() {
        return score;
    }

    public LimitBreachRequest copy() {
        return new LimitBreachRequest(code, label, externalRef, notes, contactEmail, score, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
