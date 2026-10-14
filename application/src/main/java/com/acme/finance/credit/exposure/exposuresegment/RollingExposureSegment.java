package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.text.Text;

/** A rolling exposure segment. Its code is unique within a tenant. */
public final class RollingExposureSegment {
    private String code;
    private String label;
    private String summary;
    private final String category;
    private double ratio;
    private final String locale;
    private final String title;
    private RollingExposureSegmentStatus status;

    public RollingExposureSegment(
            String code,
            String label,
            String summary,
            String category,
            double ratio,
            String locale,
            String title,
            RollingExposureSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.summary = summary;
        this.category = category;
        this.ratio = ratio;
        this.locale = locale;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getCategory() {
        return category;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getLocale() {
        return locale;
    }

    public String getTitle() {
        return title;
    }

    public RollingExposureSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(RollingExposureSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingExposureSegmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == RollingExposureSegmentStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == RollingExposureSegmentStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RollingExposureSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling exposure segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return ratio;
    }

    public RollingExposureSegment copy() {
        return new RollingExposureSegment(code, label, summary, category, ratio, locale, title, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
