package com.acme.finance.credit.exposure.claim;

import com.acme.finance.kit.text.Text;

/** One exposure quota, with what the planners need to act on it. */
public final class ExposureQuota {
    private final String code;
    private String label;
    private final String contactEmail;
    private final String channel;
    private final int bookingDate;
    private double threshold;
    private final String costCenter;
    private double principal;
    private final int graceDays;
    private final String segment;
    private ExposureQuotaStatus status;

    public ExposureQuota(
            String code,
            String label,
            String contactEmail,
            String channel,
            int bookingDate,
            double threshold,
            String costCenter,
            double principal,
            int graceDays,
            String segment,
            ExposureQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.channel = channel;
        this.bookingDate = bookingDate;
        this.threshold = threshold;
        this.costCenter = costCenter;
        this.principal = principal;
        this.graceDays = graceDays;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getChannel() {
        return channel;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getSegment() {
        return segment;
    }

    public ExposureQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureQuotaStatus status) {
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

    public boolean canMoveTo(ExposureQuotaStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ExposureQuotaStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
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

    public void moveTo(ExposureQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "exposure quota", code);
    }

    public double adjustedLoad() {
        return Math.round((threshold - (double) graceDays) * 100.0) / 100.0;
    }

    public ExposureQuota copy() {
        return new ExposureQuota(
                code,
                label,
                contactEmail,
                channel,
                bookingDate,
                threshold,
                costCenter,
                principal,
                graceDays,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
