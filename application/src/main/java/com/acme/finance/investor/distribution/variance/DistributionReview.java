package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a distribution review and its current status. */
public final class DistributionReview {
    private String code;
    private String title;
    private final Map<String, String> attributes;
    private final String source;
    private final int tenorDays;
    private int revision;
    private DistributionReviewStatus status;

    public DistributionReview(
            String code,
            String title,
            Map<String, String> attributes,
            String source,
            int tenorDays,
            int revision,
            DistributionReviewStatus status) {
        this.code = code;
        this.title = title;
        this.attributes = attributes;
        this.source = source;
        this.tenorDays = tenorDays;
        this.revision = revision;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getSource() {
        return source;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public DistributionReviewStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionReviewStatus status) {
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

    public boolean canMoveTo(DistributionReviewStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == DistributionReviewStatus.ARCHIVED;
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

    public void moveTo(DistributionReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "distribution review", code);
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

    public double projectedLoad() {
        return Math.round((double) tenorDays * (double) revision * 100.0) / 100.0;
    }

    public DistributionReview copy() {
        return new DistributionReview(code, title, attributes, source, tenorDays, revision, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
