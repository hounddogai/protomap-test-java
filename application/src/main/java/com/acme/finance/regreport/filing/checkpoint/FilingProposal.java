package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.text.Text;

/** The record of a filing proposal and its current status. */
public final class FilingProposal {
    private final String code;
    private final String name;
    private final double cost;
    private final boolean pinned;
    private final double fxRate;
    private int startsAt;
    private final double score;
    private final int valueDate;
    private FilingProposalStatus status;

    public FilingProposal(
            String code,
            String name,
            double cost,
            boolean pinned,
            double fxRate,
            int startsAt,
            double score,
            int valueDate,
            FilingProposalStatus status) {
        this.code = code;
        this.name = name;
        this.cost = cost;
        this.pinned = pinned;
        this.fxRate = fxRate;
        this.startsAt = startsAt;
        this.score = score;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getScore() {
        return score;
    }

    public int getValueDate() {
        return valueDate;
    }

    public FilingProposalStatus getStatus() {
        return status;
    }

    public void setStatus(FilingProposalStatus status) {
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

    public boolean canMoveTo(FilingProposalStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FilingProposalStatus.REJECTED;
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
                return next == FilingProposalStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FilingProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveExposure() {
        return Math.round(((double) valueDate - cost) * 100.0) / 100.0;
    }

    public FilingProposal copy() {
        return new FilingProposal(code, name, cost, pinned, fxRate, startsAt, score, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
