package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One weighted forecast variance, with what the planners need to act on it. */
public final class WeightedForecastVariance {
    private String code;
    private String label;
    private final double score;
    private final Map<String, String> attributes;
    private int graceDays;
    private int revision;
    private double principal;
    private final double threshold;
    private WeightedForecastVarianceStatus status;

    public WeightedForecastVariance(
            String code,
            String label,
            double score,
            Map<String, String> attributes,
            int graceDays,
            int revision,
            double principal,
            double threshold,
            WeightedForecastVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.attributes = attributes;
        this.graceDays = graceDays;
        this.revision = revision;
        this.principal = principal;
        this.threshold = threshold;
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

    public double getScore() {
        return score;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getThreshold() {
        return threshold;
    }

    public WeightedForecastVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedForecastVarianceStatus status) {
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

    public boolean canMoveTo(WeightedForecastVarianceStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == WeightedForecastVarianceStatus.GRANTED || next == WeightedForecastVarianceStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(WeightedForecastVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted forecast variance %s cannot move from %s to %s", code, status, next));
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

    public double effectiveTotal() {
        return Math.round((threshold + principal) * 100.0) / 100.0;
    }

    public WeightedForecastVariance copy() {
        return new WeightedForecastVariance(
                code,
                label,
                score,
                attributes,
                graceDays,
                revision,
                principal,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
