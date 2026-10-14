package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a headcount plan snapshot and its current status. */
public final class HeadcountPlanSnapshot {
    private final String code;
    private final String label;
    private final int batchSize;
    private int startsAt;
    private final String locale;
    private final String fiscalPeriod;
    private final String title;
    private final String description;
    private final double budget;
    private final String externalRef;
    private final String reviewer;
    private HeadcountPlanSnapshotStatus status;

    public HeadcountPlanSnapshot(
            String code,
            String label,
            int batchSize,
            int startsAt,
            String locale,
            String fiscalPeriod,
            String title,
            String description,
            double budget,
            String externalRef,
            String reviewer,
            HeadcountPlanSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.startsAt = startsAt;
        this.locale = locale;
        this.fiscalPeriod = fiscalPeriod;
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.externalRef = externalRef;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getLocale() {
        return locale;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public double getBudget() {
        return budget;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getReviewer() {
        return reviewer;
    }

    public HeadcountPlanSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanSnapshotStatus status) {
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

    public boolean canMoveTo(HeadcountPlanSnapshotStatus next) {
        switch (status) {
            case CREATED -> {
                return next == HeadcountPlanSnapshotStatus.VALIDATED;
            }
            case VALIDATED -> {
                return next == HeadcountPlanSnapshotStatus.PUBLISHED || next == HeadcountPlanSnapshotStatus.RETIRED;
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

    public void moveTo(HeadcountPlanSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "headcount plan snapshot", code);
    }

    public double projectedExposure() {
        return Math.round(((double) batchSize + (double) startsAt) * 100.0) / 100.0;
    }

    public HeadcountPlanSnapshot copy() {
        return new HeadcountPlanSnapshot(
                code,
                label,
                batchSize,
                startsAt,
                locale,
                fiscalPeriod,
                title,
                description,
                budget,
                externalRef,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
