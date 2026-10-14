package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.kit.text.Text;

/** The record of a primary right of use tier and its current status. */
public final class PrimaryRightOfUseTier {
    private final String code;
    private final String title;
    private final String reviewer;
    private String locale;
    private final double exposure;
    private final double ratio;
    private final boolean visible;
    private final String fiscalPeriod;
    private final String entityCode;
    private final double score;
    private final double ceiling;
    private PrimaryRightOfUseTierStatus status;

    public PrimaryRightOfUseTier(
            String code,
            String title,
            String reviewer,
            String locale,
            double exposure,
            double ratio,
            boolean visible,
            String fiscalPeriod,
            String entityCode,
            double score,
            double ceiling,
            PrimaryRightOfUseTierStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.locale = locale;
        this.exposure = exposure;
        this.ratio = ratio;
        this.visible = visible;
        this.fiscalPeriod = fiscalPeriod;
        this.entityCode = entityCode;
        this.score = score;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getExposure() {
        return exposure;
    }

    public double getRatio() {
        return ratio;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getScore() {
        return score;
    }

    public double getCeiling() {
        return ceiling;
    }

    public PrimaryRightOfUseTierStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryRightOfUseTierStatus status) {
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

    public boolean canMoveTo(PrimaryRightOfUseTierStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PrimaryRightOfUseTierStatus.STOPPED;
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

    public void moveTo(PrimaryRightOfUseTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary right of use tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedLoad() {
        return Math.round(score * ceiling * 100.0) / 100.0;
    }

    public PrimaryRightOfUseTier copy() {
        return new PrimaryRightOfUseTier(
                code,
                title,
                reviewer,
                locale,
                exposure,
                ratio,
                visible,
                fiscalPeriod,
                entityCode,
                score,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
