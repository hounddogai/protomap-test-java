package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a credit line snapshot and its current status. */
public final class CreditLineSnapshot {
    private final String code;
    private final String name;
    private final String summary;
    private final double score;
    private final int windowDays;
    private final double weight;
    private CreditLineSnapshotStatus status;

    public CreditLineSnapshot(
            String code,
            String name,
            String summary,
            double score,
            int windowDays,
            double weight,
            CreditLineSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.score = score;
        this.windowDays = windowDays;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSummary() {
        return summary;
    }

    public double getScore() {
        return score;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getWeight() {
        return weight;
    }

    public CreditLineSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineSnapshotStatus status) {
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

    public boolean canMoveTo(CreditLineSnapshotStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == CreditLineSnapshotStatus.REVOKED || next == CreditLineSnapshotStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CreditLineSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveLoad() {
        return Math.round((weight - score) * 100.0) / 100.0;
    }

    public CreditLineSnapshot copy() {
        return new CreditLineSnapshot(code, name, summary, score, windowDays, weight, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
