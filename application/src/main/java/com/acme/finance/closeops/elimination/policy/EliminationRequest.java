package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.text.Text;

/** One elimination request, with what the planners need to act on it. */
public final class EliminationRequest {
    private final String code;
    private final String label;
    private final boolean active;
    private final int quantity;
    private int endsAt;
    private final String summary;
    private EliminationRequestStatus status;

    public EliminationRequest(
            String code,
            String label,
            boolean active,
            int quantity,
            int endsAt,
            String summary,
            EliminationRequestStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.quantity = quantity;
        this.endsAt = endsAt;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isActive() {
        return active;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getSummary() {
        return summary;
    }

    public EliminationRequestStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationRequestStatus status) {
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

    public boolean canMoveTo(EliminationRequestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == EliminationRequestStatus.VALIDATED;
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
                return next == EliminationRequestStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(EliminationRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round(((double) quantity + (double) endsAt) * 100.0) / 100.0;
    }

    public EliminationRequest copy() {
        return new EliminationRequest(code, label, active, quantity, endsAt, summary, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
