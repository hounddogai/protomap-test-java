package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.text.Text;

/** A manual submission record. Its code is unique within a tenant. */
public final class ManualSubmissionRecord {
    private String code;
    private String name;
    private final int windowDays;
    private final double rate;
    private int batchSize;
    private int expiresAt;
    private final int startsAt;
    private final boolean archived;
    private String summary;
    private ManualSubmissionRecordStatus status;

    public ManualSubmissionRecord(
            String code,
            String name,
            int windowDays,
            double rate,
            int batchSize,
            int expiresAt,
            int startsAt,
            boolean archived,
            String summary,
            ManualSubmissionRecordStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.rate = rate;
        this.batchSize = batchSize;
        this.expiresAt = expiresAt;
        this.startsAt = startsAt;
        this.archived = archived;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getRate() {
        return rate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public ManualSubmissionRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ManualSubmissionRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualSubmissionRecordStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == ManualSubmissionRecordStatus.REVOKED || next == ManualSubmissionRecordStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == ManualSubmissionRecordStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ManualSubmissionRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual submission record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedTotal() {
        return Math.round(((double) windowDays - (double) startsAt) * 100.0) / 100.0;
    }

    public ManualSubmissionRecord copy() {
        return new ManualSubmissionRecord(
                code,
                name,
                windowDays,
                rate,
                batchSize,
                expiresAt,
                startsAt,
                archived,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
