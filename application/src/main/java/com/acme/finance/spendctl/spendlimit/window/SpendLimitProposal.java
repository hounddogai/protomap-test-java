package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.text.Text;

/** A spend limit proposal as the spend limit team keeps it. */
public final class SpendLimitProposal {
    private final String code;
    private final String name;
    private final int batchSize;
    private final String category;
    private final int attempts;
    private final double weight;
    private final String region;
    private int startsAt;
    private final double score;
    private final String notes;
    private SpendLimitProposalStatus status;

    public SpendLimitProposal(
            String code,
            String name,
            int batchSize,
            String category,
            int attempts,
            double weight,
            String region,
            int startsAt,
            double score,
            String notes,
            SpendLimitProposalStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.category = category;
        this.attempts = attempts;
        this.weight = weight;
        this.region = region;
        this.startsAt = startsAt;
        this.score = score;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getCategory() {
        return category;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getWeight() {
        return weight;
    }

    public String getRegion() {
        return region;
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

    public String getNotes() {
        return notes;
    }

    public SpendLimitProposalStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SpendLimitProposalStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == SpendLimitProposalStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "spend limit proposal", code);
    }

    public double weightedTotal() {
        return Math.round((weight + (double) attempts) * 100.0) / 100.0;
    }

    public SpendLimitProposal copy() {
        return new SpendLimitProposal(
                code,
                name,
                batchSize,
                category,
                attempts,
                weight,
                region,
                startsAt,
                score,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
