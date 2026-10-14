package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A scheduled tax lot audit as the tax lot team keeps it. */
public final class ScheduledTaxLotAudit {
    private final String code;
    private String title;
    private double ratio;
    private double threshold;
    private final int bookingDate;
    private final boolean visible;
    private final List<String> tags;
    private String timezone;
    private String description;
    private final String costCenter;
    private final String summary;
    private ScheduledTaxLotAuditStatus status;

    public ScheduledTaxLotAudit(
            String code,
            String title,
            double ratio,
            double threshold,
            int bookingDate,
            boolean visible,
            List<String> tags,
            String timezone,
            String description,
            String costCenter,
            String summary,
            ScheduledTaxLotAuditStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.threshold = threshold;
        this.bookingDate = bookingDate;
        this.visible = visible;
        this.tags = tags;
        this.timezone = timezone;
        this.description = description;
        this.costCenter = costCenter;
        this.summary = summary;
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

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public boolean isVisible() {
        return visible;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getSummary() {
        return summary;
    }

    public ScheduledTaxLotAuditStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledTaxLotAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledTaxLotAuditStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ScheduledTaxLotAuditStatus.RESOLVED || next == ScheduledTaxLotAuditStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ScheduledTaxLotAuditStatus.REOPENED;
            }
            case REOPENED -> {
                return next == ScheduledTaxLotAuditStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledTaxLotAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled tax lot audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedExposure() {
        return Math.round(((double) bookingDate + ratio) * 100.0) / 100.0;
    }

    public ScheduledTaxLotAudit copy() {
        return new ScheduledTaxLotAudit(
                code,
                title,
                ratio,
                threshold,
                bookingDate,
                visible,
                tags,
                timezone,
                description,
                costCenter,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
