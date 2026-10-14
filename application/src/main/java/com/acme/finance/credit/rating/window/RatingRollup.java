package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.text.Text;

/** The record of a rating rollup and its current status. */
public final class RatingRollup {
    private String code;
    private final String title;
    private final String checksum;
    private double fxRate;
    private String source;
    private final double floorValue;
    private final boolean archived;
    private final String ledgerCode;
    private final String category;
    private final double rate;
    private RatingRollupStatus status;

    public RatingRollup(
            String code,
            String title,
            String checksum,
            double fxRate,
            String source,
            double floorValue,
            boolean archived,
            String ledgerCode,
            String category,
            double rate,
            RatingRollupStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.fxRate = fxRate;
        this.source = source;
        this.floorValue = floorValue;
        this.archived = archived;
        this.ledgerCode = ledgerCode;
        this.category = category;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getCategory() {
        return category;
    }

    public double getRate() {
        return rate;
    }

    public RatingRollupStatus getStatus() {
        return status;
    }

    public void setStatus(RatingRollupStatus status) {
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

    public boolean canMoveTo(RatingRollupStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RatingRollupStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == RatingRollupStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RatingRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round((fxRate - rate) * 100.0) / 100.0;
    }

    public RatingRollup copy() {
        return new RatingRollup(
                code,
                title,
                checksum,
                fxRate,
                source,
                floorValue,
                archived,
                ledgerCode,
                category,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
