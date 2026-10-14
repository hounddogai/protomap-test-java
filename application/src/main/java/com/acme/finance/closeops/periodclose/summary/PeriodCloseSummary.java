package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.text.Text;

/** A period close summary as the period close team keeps it. */
public final class PeriodCloseSummary {
    private String code;
    private final String title;
    private String ownerId;
    private int expiresAt;
    private final double margin;
    private String externalRef;
    private final String name;
    private final String region;
    private final String summary;
    private final String contactEmail;
    private PeriodCloseSummaryStatus status;

    public PeriodCloseSummary(
            String code,
            String title,
            String ownerId,
            int expiresAt,
            double margin,
            String externalRef,
            String name,
            String region,
            String summary,
            String contactEmail,
            PeriodCloseSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.expiresAt = expiresAt;
        this.margin = margin;
        this.externalRef = externalRef;
        this.name = name;
        this.region = region;
        this.summary = summary;
        this.contactEmail = contactEmail;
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

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getMargin() {
        return margin;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public String getSummary() {
        return summary;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public PeriodCloseSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PeriodCloseSummaryStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == PeriodCloseSummaryStatus.DONE || next == PeriodCloseSummaryStatus.FAILED;
            }
            case RUNNING -> {
                return next == PeriodCloseSummaryStatus.DONE || next == PeriodCloseSummaryStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "period close summary", code);
    }

    public double adjustedExposure() {
        return Math.round(margin * (double) expiresAt * 100.0) / 100.0;
    }

    public PeriodCloseSummary copy() {
        return new PeriodCloseSummary(
                code,
                title,
                ownerId,
                expiresAt,
                margin,
                externalRef,
                name,
                region,
                summary,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
