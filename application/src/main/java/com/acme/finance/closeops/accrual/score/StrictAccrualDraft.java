package com.acme.finance.closeops.accrual.score;

import com.acme.finance.kit.text.Text;

/** One strict accrual draft, with what the planners need to act on it. */
public final class StrictAccrualDraft {
    private final String code;
    private final String name;
    private final String label;
    private final int durationMinutes;
    private final double score;
    private int endsAt;
    private final String notes;
    private final String externalRef;
    private final String checksum;
    private StrictAccrualDraftStatus status;

    public StrictAccrualDraft(
            String code,
            String name,
            String label,
            int durationMinutes,
            double score,
            int endsAt,
            String notes,
            String externalRef,
            String checksum,
            StrictAccrualDraftStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.score = score;
        this.endsAt = endsAt;
        this.notes = notes;
        this.externalRef = externalRef;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLabel() {
        return label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getScore() {
        return score;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getNotes() {
        return notes;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getChecksum() {
        return checksum;
    }

    public StrictAccrualDraftStatus getStatus() {
        return status;
    }

    public void setStatus(StrictAccrualDraftStatus status) {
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

    public boolean canMoveTo(StrictAccrualDraftStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == StrictAccrualDraftStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(StrictAccrualDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict accrual draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "strict accrual draft", code);
    }

    public double weightedLoad() {
        return Math.round(((double) endsAt - (double) durationMinutes) * 100.0) / 100.0;
    }

    public StrictAccrualDraft copy() {
        return new StrictAccrualDraft(
                code,
                name,
                label,
                durationMinutes,
                score,
                endsAt,
                notes,
                externalRef,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
