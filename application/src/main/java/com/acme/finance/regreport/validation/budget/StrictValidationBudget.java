package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.text.Text;

/** A strict validation budget as the validation team keeps it. */
public final class StrictValidationBudget {
    private final String code;
    private final String name;
    private final String glAccount;
    private final boolean pinned;
    private final int limit;
    private final int attempts;
    private StrictValidationBudgetStatus status;

    public StrictValidationBudget(
            String code,
            String name,
            String glAccount,
            boolean pinned,
            int limit,
            int attempts,
            StrictValidationBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.pinned = pinned;
        this.limit = limit;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getLimit() {
        return limit;
    }

    public int getAttempts() {
        return attempts;
    }

    public StrictValidationBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(StrictValidationBudgetStatus status) {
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

    public boolean canMoveTo(StrictValidationBudgetStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == StrictValidationBudgetStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(StrictValidationBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict validation budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedLoad() {
        return Math.round(((double) limit + (double) attempts) * 100.0) / 100.0;
    }

    public StrictValidationBudget copy() {
        return new StrictValidationBudget(code, name, glAccount, pinned, limit, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
