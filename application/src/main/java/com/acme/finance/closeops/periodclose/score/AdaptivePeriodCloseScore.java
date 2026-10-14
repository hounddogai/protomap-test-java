package com.acme.finance.closeops.periodclose.score;

import com.acme.finance.kit.text.Text;

/** One adaptive period close score, with what the planners need to act on it. */
public final class AdaptivePeriodCloseScore {
    private final String code;
    private String name;
    private double ratio;
    private int revision;
    private String fiscalPeriod;
    private AdaptivePeriodCloseScoreStatus status;

    public AdaptivePeriodCloseScore(
            String code,
            String name,
            double ratio,
            int revision,
            String fiscalPeriod,
            AdaptivePeriodCloseScoreStatus status) {
        this.code = code;
        this.name = name;
        this.ratio = ratio;
        this.revision = revision;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public AdaptivePeriodCloseScoreStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptivePeriodCloseScoreStatus status) {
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

    public boolean canMoveTo(AdaptivePeriodCloseScoreStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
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
                return next == AdaptivePeriodCloseScoreStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AdaptivePeriodCloseScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive period close score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedValue() {
        return Math.round((ratio + (double) revision) * 100.0) / 100.0;
    }

    public AdaptivePeriodCloseScore copy() {
        return new AdaptivePeriodCloseScore(code, name, ratio, revision, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
