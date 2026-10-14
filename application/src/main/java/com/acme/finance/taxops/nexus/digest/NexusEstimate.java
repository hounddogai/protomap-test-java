package com.acme.finance.taxops.nexus.digest;

import com.acme.finance.kit.text.Text;

/** A nexus estimate as the nexus team keeps it. */
public final class NexusEstimate {
    private final String code;
    private final String label;
    private final int windowDays;
    private String category;
    private String reviewer;
    private int version;
    private final String locale;
    private NexusEstimateStatus status;

    public NexusEstimate(
            String code,
            String label,
            int windowDays,
            String category,
            String reviewer,
            int version,
            String locale,
            NexusEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.category = category;
        this.reviewer = reviewer;
        this.version = version;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getLocale() {
        return locale;
    }

    public NexusEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(NexusEstimateStatus status) {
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

    public boolean canMoveTo(NexusEstimateStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == NexusEstimateStatus.REVOKED || next == NexusEstimateStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NexusEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedVolume() {
        return Math.round(((double) version + (double) windowDays) * 100.0) / 100.0;
    }

    public NexusEstimate copy() {
        return new NexusEstimate(code, label, windowDays, category, reviewer, version, locale, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
