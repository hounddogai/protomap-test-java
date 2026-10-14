package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.text.Text;

/** A nexus budget as the nexus team keeps it. */
public final class NexusBudget {
    private final String code;
    private final String label;
    private final double score;
    private final int sequence;
    private int startsAt;
    private final boolean approved;
    private NexusBudgetStatus status;

    public NexusBudget(
            String code,
            String label,
            double score,
            int sequence,
            int startsAt,
            boolean approved,
            NexusBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.sequence = sequence;
        this.startsAt = startsAt;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getScore() {
        return score;
    }

    public int getSequence() {
        return sequence;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public NexusBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(NexusBudgetStatus status) {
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

    public boolean canMoveTo(NexusBudgetStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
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

    public void moveTo(NexusBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedTotal() {
        return Math.round((score - (double) startsAt) * 100.0) / 100.0;
    }

    public NexusBudget copy() {
        return new NexusBudget(code, label, score, sequence, startsAt, approved, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
