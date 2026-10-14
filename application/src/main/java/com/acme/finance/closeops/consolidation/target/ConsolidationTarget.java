package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.text.Text;

/** One consolidation target, with what the planners need to act on it. */
public final class ConsolidationTarget {
    private final String code;
    private final String title;
    private final String description;
    private final int attempts;
    private int expiresAt;
    private final String externalRef;
    private ConsolidationTargetStatus status;

    public ConsolidationTarget(
            String code,
            String title,
            String description,
            int attempts,
            int expiresAt,
            String externalRef,
            ConsolidationTargetStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.attempts = attempts;
        this.expiresAt = expiresAt;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public ConsolidationTargetStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationTargetStatus status) {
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

    public boolean canMoveTo(ConsolidationTargetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ConsolidationTargetStatus.FAILED;
            }
            case RUNNING -> {
                return next == ConsolidationTargetStatus.FAILED;
            }
            case DONE -> {
                return next == ConsolidationTargetStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netLoad() {
        return Math.round((double) attempts * (double) expiresAt * 100.0) / 100.0;
    }

    public ConsolidationTarget copy() {
        return new ConsolidationTarget(code, title, description, attempts, expiresAt, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
