package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.kit.text.Text;

/** One reconciliation request, with what the planners need to act on it. */
public final class ReconciliationRequest {
    private final String code;
    private final String name;
    private final String source;
    private final int quantity;
    private final boolean visible;
    private final String contactEmail;
    private final String reviewer;
    private ReconciliationRequestStatus status;

    public ReconciliationRequest(
            String code,
            String name,
            String source,
            int quantity,
            boolean visible,
            String contactEmail,
            String reviewer,
            ReconciliationRequestStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.quantity = quantity;
        this.visible = visible;
        this.contactEmail = contactEmail;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSource() {
        return source;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getReviewer() {
        return reviewer;
    }

    public ReconciliationRequestStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationRequestStatus status) {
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

    public boolean canMoveTo(ReconciliationRequestStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == ReconciliationRequestStatus.FAILED;
            }
            case DONE -> {
                return next == ReconciliationRequestStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public ReconciliationRequest copy() {
        return new ReconciliationRequest(code, name, source, quantity, visible, contactEmail, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
