package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.text.Text;

/** One covenant digest, with what the planners need to act on it. */
public final class CovenantDigest {
    private String code;
    private final String label;
    private final boolean pinned;
    private final boolean archived;
    private int endsAt;
    private CovenantDigestStatus status;

    public CovenantDigest(
            String code,
            String label,
            boolean pinned,
            boolean archived,
            int endsAt,
            CovenantDigestStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.archived = archived;
        this.endsAt = endsAt;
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

    public boolean isPinned() {
        return pinned;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public CovenantDigestStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CovenantDigestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == CovenantDigestStatus.IN_PROGRESS || next == CovenantDigestStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == CovenantDigestStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == CovenantDigestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(CovenantDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "covenant digest", code);
    }

    public double measuredValue() {
        return (double) endsAt;
    }

    public CovenantDigest copy() {
        return new CovenantDigest(code, label, pinned, archived, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
