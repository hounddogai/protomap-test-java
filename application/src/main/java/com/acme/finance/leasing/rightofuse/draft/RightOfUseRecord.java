package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A right of use record as the right of use team keeps it. */
public final class RightOfUseRecord {
    private final String code;
    private final String label;
    private final String reviewer;
    private final double margin;
    private int revision;
    private final Map<String, String> attributes;
    private final double fxRate;
    private RightOfUseRecordStatus status;

    public RightOfUseRecord(
            String code,
            String label,
            String reviewer,
            double margin,
            int revision,
            Map<String, String> attributes,
            double fxRate,
            RightOfUseRecordStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.margin = margin;
        this.revision = revision;
        this.attributes = attributes;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getMargin() {
        return margin;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getFxRate() {
        return fxRate;
    }

    public RightOfUseRecordStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RightOfUseRecordStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == RightOfUseRecordStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == RightOfUseRecordStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double weightedExposure() {
        return Math.round((double) revision * margin * 100.0) / 100.0;
    }

    public RightOfUseRecord copy() {
        return new RightOfUseRecord(code, label, reviewer, margin, revision, attributes, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
