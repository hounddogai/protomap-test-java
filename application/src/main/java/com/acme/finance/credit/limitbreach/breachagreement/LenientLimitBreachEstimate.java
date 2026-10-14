package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.text.Text;

/** One lenient limit breach estimate, with what the planners need to act on it. */
public final class LenientLimitBreachEstimate {
    private final String code;
    private final String label;
    private final String glAccount;
    private final int attempts;
    private final int retries;
    private final String ownerId;
    private final boolean visible;
    private LenientLimitBreachEstimateStatus status;

    public LenientLimitBreachEstimate(
            String code,
            String label,
            String glAccount,
            int attempts,
            int retries,
            String ownerId,
            boolean visible,
            LenientLimitBreachEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.glAccount = glAccount;
        this.attempts = attempts;
        this.retries = retries;
        this.ownerId = ownerId;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getRetries() {
        return retries;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isVisible() {
        return visible;
    }

    public LenientLimitBreachEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(LenientLimitBreachEstimateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientLimitBreachEstimateStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == LenientLimitBreachEstimateStatus.RESOLVED || next == LenientLimitBreachEstimateStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientLimitBreachEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient limit breach estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveValue() {
        return Math.round(((double) attempts - (double) retries) * 100.0) / 100.0;
    }

    public LenientLimitBreachEstimate copy() {
        return new LenientLimitBreachEstimate(code, label, glAccount, attempts, retries, ownerId, visible, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
