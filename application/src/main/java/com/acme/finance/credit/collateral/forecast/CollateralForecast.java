package com.acme.finance.credit.collateral.forecast;

import com.acme.finance.kit.text.Text;

/** A collateral forecast as the collateral team keeps it. */
public final class CollateralForecast {
    private final String code;
    private final String title;
    private final String category;
    private int revision;
    private final String source;
    private final int batchSize;
    private final double approvalLimit;
    private CollateralForecastStatus status;

    public CollateralForecast(
            String code,
            String title,
            String category,
            int revision,
            String source,
            int batchSize,
            double approvalLimit,
            CollateralForecastStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.revision = revision;
        this.source = source;
        this.batchSize = batchSize;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getSource() {
        return source;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public CollateralForecastStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CollateralForecastStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CollateralForecastStatus.PENDING || next == CollateralForecastStatus.ACTIVE;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CollateralForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveExposure() {
        return Math.round(approvalLimit * (double) revision * 100.0) / 100.0;
    }

    public CollateralForecast copy() {
        return new CollateralForecast(code, title, category, revision, source, batchSize, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
