package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.text.Text;

/** One capital call variance, with what the planners need to act on it. */
public final class CapitalCallVariance {
    private final String code;
    private final String label;
    private final double cost;
    private final String title;
    private final boolean archived;
    private final String region;
    private final double score;
    private int startsAt;
    private final String checksum;
    private final String counterparty;
    private CapitalCallVarianceStatus status;

    public CapitalCallVariance(
            String code,
            String label,
            double cost,
            String title,
            boolean archived,
            String region,
            double score,
            int startsAt,
            String checksum,
            String counterparty,
            CapitalCallVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.cost = cost;
        this.title = title;
        this.archived = archived;
        this.region = region;
        this.score = score;
        this.startsAt = startsAt;
        this.checksum = checksum;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getCost() {
        return cost;
    }

    public String getTitle() {
        return title;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getRegion() {
        return region;
    }

    public double getScore() {
        return score;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public CapitalCallVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallVarianceStatus status) {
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

    public boolean canMoveTo(CapitalCallVarianceStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(CapitalCallVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "capital call variance", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) startsAt + score) * 100.0) / 100.0;
    }

    public CapitalCallVariance copy() {
        return new CapitalCallVariance(
                code,
                label,
                cost,
                title,
                archived,
                region,
                score,
                startsAt,
                checksum,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
