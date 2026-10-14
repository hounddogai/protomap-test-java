package com.acme.finance.investor.commitment.draft;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A commitment draft. Its code is unique within a tenant. */
public final class CommitmentDraft {
    private final String code;
    private final String label;
    private int windowDays;
    private final String region;
    private double fxRate;
    private final Map<String, String> attributes;
    private int sequence;
    private CommitmentDraftStatus status;

    public CommitmentDraft(
            String code,
            String label,
            int windowDays,
            String region,
            double fxRate,
            Map<String, String> attributes,
            int sequence,
            CommitmentDraftStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.region = region;
        this.fxRate = fxRate;
        this.attributes = attributes;
        this.sequence = sequence;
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

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getRegion() {
        return region;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public CommitmentDraftStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentDraftStatus status) {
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

    public boolean canMoveTo(CommitmentDraftStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CommitmentDraftStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == CommitmentDraftStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CommitmentDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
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

    public double effectiveValue() {
        return Math.round(((double) sequence - fxRate) * 100.0) / 100.0;
    }

    public CommitmentDraft copy() {
        return new CommitmentDraft(code, label, windowDays, region, fxRate, attributes, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
