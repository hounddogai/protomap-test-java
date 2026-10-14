package com.acme.finance.cashmgmt.sweep.forecast;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A sweep template as the sweep team keeps it. */
public final class SweepTemplate {
    private final String code;
    private String title;
    private int updatedAt;
    private int revision;
    private String timezone;
    private final int quantity;
    private final int attempts;
    private final double maximum;
    private final int createdAt;
    private final List<String> tags;
    private final double discount;
    private SweepTemplateStatus status;

    public SweepTemplate(
            String code,
            String title,
            int updatedAt,
            int revision,
            String timezone,
            int quantity,
            int attempts,
            double maximum,
            int createdAt,
            List<String> tags,
            double discount,
            SweepTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.revision = revision;
        this.timezone = timezone;
        this.quantity = quantity;
        this.attempts = attempts;
        this.maximum = maximum;
        this.createdAt = createdAt;
        this.tags = tags;
        this.discount = discount;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getDiscount() {
        return discount;
    }

    public SweepTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(SweepTemplateStatus status) {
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

    public boolean canMoveTo(SweepTemplateStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SweepTemplateStatus.READY || next == SweepTemplateStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == SweepTemplateStatus.DRAINING || next == SweepTemplateStatus.STOPPED;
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

    public void moveTo(SweepTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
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

    public double weightedLoad() {
        return Math.round((double) createdAt * (double) updatedAt * 100.0) / 100.0;
    }

    public SweepTemplate copy() {
        return new SweepTemplate(
                code,
                title,
                updatedAt,
                revision,
                timezone,
                quantity,
                attempts,
                maximum,
                createdAt,
                tags,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
