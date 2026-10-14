package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One limit breach forecast, with what the planners need to act on it. */
public final class LimitBreachForecast {
    private final String code;
    private String label;
    private final double discount;
    private final int attempts;
    private final String unit;
    private final double exposure;
    private final List<String> tags;
    private LimitBreachForecastStatus status;

    public LimitBreachForecast(
            String code,
            String label,
            double discount,
            int attempts,
            String unit,
            double exposure,
            List<String> tags,
            LimitBreachForecastStatus status) {
        this.code = code;
        this.label = label;
        this.discount = discount;
        this.attempts = attempts;
        this.unit = unit;
        this.exposure = exposure;
        this.tags = tags;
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

    public double getDiscount() {
        return discount;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getUnit() {
        return unit;
    }

    public double getExposure() {
        return exposure;
    }

    public List<String> getTags() {
        return tags;
    }

    public LimitBreachForecastStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachForecastStatus status) {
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

    public boolean canMoveTo(LimitBreachForecastStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LimitBreachForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedVolume() {
        return Math.round(((double) attempts + exposure) * 100.0) / 100.0;
    }

    public LimitBreachForecast copy() {
        return new LimitBreachForecast(code, label, discount, attempts, unit, exposure, tags, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
