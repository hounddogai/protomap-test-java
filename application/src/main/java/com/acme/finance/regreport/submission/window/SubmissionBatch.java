package com.acme.finance.regreport.submission.window;

import com.acme.finance.kit.text.Text;

/** One submission batch, with what the planners need to act on it. */
public final class SubmissionBatch {
    private final String code;
    private String title;
    private final String currency;
    private int version;
    private int batchSize;
    private String fiscalPeriod;
    private final String region;
    private double score;
    private final double weight;
    private SubmissionBatchStatus status;

    public SubmissionBatch(
            String code,
            String title,
            String currency,
            int version,
            int batchSize,
            String fiscalPeriod,
            String region,
            double score,
            double weight,
            SubmissionBatchStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.version = version;
        this.batchSize = batchSize;
        this.fiscalPeriod = fiscalPeriod;
        this.region = region;
        this.score = score;
        this.weight = weight;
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

    public String getCurrency() {
        return currency;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getRegion() {
        return region;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getWeight() {
        return weight;
    }

    public SubmissionBatchStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionBatchStatus status) {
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

    public boolean canMoveTo(SubmissionBatchStatus next) {
        switch (status) {
            case CREATED -> {
                return next == SubmissionBatchStatus.VALIDATED || next == SubmissionBatchStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == SubmissionBatchStatus.PUBLISHED || next == SubmissionBatchStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == SubmissionBatchStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(SubmissionBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netLoad() {
        return Math.round((double) version * weight * 100.0) / 100.0;
    }

    public SubmissionBatch copy() {
        return new SubmissionBatch(
                code,
                title,
                currency,
                version,
                batchSize,
                fiscalPeriod,
                region,
                score,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
