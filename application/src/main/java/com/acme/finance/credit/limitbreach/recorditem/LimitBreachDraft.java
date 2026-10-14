package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.text.Text;

/** A limit breach draft. Its code is unique within a tenant. */
public final class LimitBreachDraft {
    private String code;
    private final String title;
    private final double approvalLimit;
    private double exposure;
    private String description;
    private final int attempts;
    private final int capacity;
    private LimitBreachDraftStatus status;

    public LimitBreachDraft(
            String code,
            String title,
            double approvalLimit,
            double exposure,
            String description,
            int attempts,
            int capacity,
            LimitBreachDraftStatus status) {
        this.code = code;
        this.title = title;
        this.approvalLimit = approvalLimit;
        this.exposure = exposure;
        this.description = description;
        this.attempts = attempts;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getCapacity() {
        return capacity;
    }

    public LimitBreachDraftStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LimitBreachDraftStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == LimitBreachDraftStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "limit breach draft", code);
    }

    public double adjustedLoad() {
        return Math.round((double) capacity * (double) attempts * 100.0) / 100.0;
    }

    public LimitBreachDraft copy() {
        return new LimitBreachDraft(code, title, approvalLimit, exposure, description, attempts, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
