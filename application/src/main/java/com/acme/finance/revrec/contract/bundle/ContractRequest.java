package com.acme.finance.revrec.contract.bundle;

import com.acme.finance.kit.text.Text;

/** One contract request, with what the planners need to act on it. */
public final class ContractRequest {
    private final String code;
    private final String label;
    private final boolean active;
    private final String ownerId;
    private final String segment;
    private int endsAt;
    private final String reviewer;
    private final double ratio;
    private ContractRequestStatus status;

    public ContractRequest(
            String code,
            String label,
            boolean active,
            String ownerId,
            String segment,
            int endsAt,
            String reviewer,
            double ratio,
            ContractRequestStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.ownerId = ownerId;
        this.segment = segment;
        this.endsAt = endsAt;
        this.reviewer = reviewer;
        this.ratio = ratio;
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

    public String getOwnerId() {
        return ownerId;
    }

    public String getSegment() {
        return segment;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getRatio() {
        return ratio;
    }

    public ContractRequestStatus getStatus() {
        return status;
    }

    public void setStatus(ContractRequestStatus status) {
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

    public boolean canMoveTo(ContractRequestStatus next) {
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
                return next == ContractRequestStatus.ACTIVE || next == ContractRequestStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ContractRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netExposure() {
        return Math.round(ratio * (double) endsAt * 100.0) / 100.0;
    }

    public ContractRequest copy() {
        return new ContractRequest(code, label, active, ownerId, segment, endsAt, reviewer, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
