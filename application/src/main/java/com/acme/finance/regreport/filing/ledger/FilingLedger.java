package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.text.Text;

/** The record of a filing ledger and its current status. */
public final class FilingLedger {
    private final String code;
    private String title;
    private int revision;
    private String region;
    private String summary;
    private final String name;
    private final int limit;
    private final int batchSize;
    private double cost;
    private FilingLedgerStatus status;

    public FilingLedger(
            String code,
            String title,
            int revision,
            String region,
            String summary,
            String name,
            int limit,
            int batchSize,
            double cost,
            FilingLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.region = region;
        this.summary = summary;
        this.name = name;
        this.limit = limit;
        this.batchSize = batchSize;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getName() {
        return name;
    }

    public int getLimit() {
        return limit;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public FilingLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(FilingLedgerStatus status) {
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

    public boolean canMoveTo(FilingLedgerStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedExposure() {
        return Math.round(cost * (double) limit * 100.0) / 100.0;
    }

    public FilingLedger copy() {
        return new FilingLedger(code, title, revision, region, summary, name, limit, batchSize, cost, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
