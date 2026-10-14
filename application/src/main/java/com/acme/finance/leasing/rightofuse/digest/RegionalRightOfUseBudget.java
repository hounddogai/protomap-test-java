package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.text.Text;

/** A regional right of use budget. Its code is unique within a tenant. */
public final class RegionalRightOfUseBudget {
    private String code;
    private final String name;
    private final String phone;
    private final int sequence;
    private final int attempts;
    private String title;
    private final double score;
    private final boolean pinned;
    private double cost;
    private RegionalRightOfUseBudgetStatus status;

    public RegionalRightOfUseBudget(
            String code,
            String name,
            String phone,
            int sequence,
            int attempts,
            String title,
            double score,
            boolean pinned,
            double cost,
            RegionalRightOfUseBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.sequence = sequence;
        this.attempts = attempts;
        this.title = title;
        this.score = score;
        this.pinned = pinned;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public int getSequence() {
        return sequence;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getScore() {
        return score;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public RegionalRightOfUseBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalRightOfUseBudgetStatus status) {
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

    public boolean canMoveTo(RegionalRightOfUseBudgetStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == RegionalRightOfUseBudgetStatus.COMPLETED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalRightOfUseBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional right of use budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netTotal() {
        return Math.round((double) sequence * score * 100.0) / 100.0;
    }

    public RegionalRightOfUseBudget copy() {
        return new RegionalRightOfUseBudget(code, name, phone, sequence, attempts, title, score, pinned, cost, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
