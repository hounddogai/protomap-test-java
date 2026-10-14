package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.text.Text;

/** A rating rule as the rating team keeps it. */
public final class RatingRule {
    private final String code;
    private String name;
    private String segment;
    private String summary;
    private final String category;
    private int version;
    private final int tenorDays;
    private final String fiscalPeriod;
    private final String source;
    private double ratio;
    private RatingRuleStatus status;

    public RatingRule(
            String code,
            String name,
            String segment,
            String summary,
            String category,
            int version,
            int tenorDays,
            String fiscalPeriod,
            String source,
            double ratio,
            RatingRuleStatus status) {
        this.code = code;
        this.name = name;
        this.segment = segment;
        this.summary = summary;
        this.category = category;
        this.version = version;
        this.tenorDays = tenorDays;
        this.fiscalPeriod = fiscalPeriod;
        this.source = source;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getSource() {
        return source;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public RatingRuleStatus getStatus() {
        return status;
    }

    public void setStatus(RatingRuleStatus status) {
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

    public boolean canMoveTo(RatingRuleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RatingRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "rating rule", code);
    }

    public double netExposure() {
        return Math.round(((double) version - ratio) * 100.0) / 100.0;
    }

    public RatingRule copy() {
        return new RatingRule(
                code,
                name,
                segment,
                summary,
                category,
                version,
                tenorDays,
                fiscalPeriod,
                source,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
