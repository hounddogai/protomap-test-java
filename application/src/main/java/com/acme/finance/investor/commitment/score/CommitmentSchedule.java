package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.text.Text;

/** A commitment schedule as the commitment team keeps it. */
public final class CommitmentSchedule {
    private final String code;
    private final String label;
    private int endsAt;
    private double score;
    private String name;
    private double cost;
    private final double rate;
    private CommitmentScheduleStatus status;

    public CommitmentSchedule(
            String code,
            String label,
            int endsAt,
            double score,
            String name,
            double cost,
            double rate,
            CommitmentScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.endsAt = endsAt;
        this.score = score;
        this.name = name;
        this.cost = cost;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getRate() {
        return rate;
    }

    public CommitmentScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentScheduleStatus status) {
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

    public boolean canMoveTo(CommitmentScheduleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CommitmentScheduleStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == CommitmentScheduleStatus.PUBLISHED || next == CommitmentScheduleStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CommitmentScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round(((double) endsAt + cost) * 100.0) / 100.0;
    }

    public CommitmentSchedule copy() {
        return new CommitmentSchedule(code, label, endsAt, score, name, cost, rate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
