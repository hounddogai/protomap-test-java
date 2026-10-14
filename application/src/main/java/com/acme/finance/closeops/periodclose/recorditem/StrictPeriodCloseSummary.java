package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.text.Text;

/** A strict period close summary as the period close team keeps it. */
public final class StrictPeriodCloseSummary {
    private final String code;
    private String title;
    private String contactEmail;
    private final String ownerId;
    private final String unit;
    private final double rate;
    private final boolean archived;
    private final String checksum;
    private StrictPeriodCloseSummaryStatus status;

    public StrictPeriodCloseSummary(
            String code,
            String title,
            String contactEmail,
            String ownerId,
            String unit,
            double rate,
            boolean archived,
            String checksum,
            StrictPeriodCloseSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.ownerId = ownerId;
        this.unit = unit;
        this.rate = rate;
        this.archived = archived;
        this.checksum = checksum;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getUnit() {
        return unit;
    }

    public double getRate() {
        return rate;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getChecksum() {
        return checksum;
    }

    public StrictPeriodCloseSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(StrictPeriodCloseSummaryStatus status) {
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

    public boolean canMoveTo(StrictPeriodCloseSummaryStatus next) {
        switch (status) {
            case NEW -> {
                return next == StrictPeriodCloseSummaryStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(StrictPeriodCloseSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict period close summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return rate;
    }

    public StrictPeriodCloseSummary copy() {
        return new StrictPeriodCloseSummary(code, title, contactEmail, ownerId, unit, rate, archived, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
