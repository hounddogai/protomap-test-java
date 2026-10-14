package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.text.Text;

/** The record of a tax return score and its current status. */
public final class TaxReturnScore {
    private final String code;
    private final String name;
    private final String region;
    private final double threshold;
    private final double margin;
    private TaxReturnScoreStatus status;

    public TaxReturnScore(
            String code,
            String name,
            String region,
            double threshold,
            double margin,
            TaxReturnScoreStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.threshold = threshold;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getMargin() {
        return margin;
    }

    public TaxReturnScoreStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnScoreStatus status) {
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

    public boolean canMoveTo(TaxReturnScoreStatus next) {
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

    public void moveTo(TaxReturnScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tax return score", code);
    }

    public double effectiveValue() {
        return Math.round(margin * threshold * 100.0) / 100.0;
    }

    public TaxReturnScore copy() {
        return new TaxReturnScore(code, name, region, threshold, margin, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
