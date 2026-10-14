package com.acme.finance.leasing.rightofuse.budget;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One tiered right of use budget, with what the planners need to act on it. */
public final class TieredRightOfUseBudget {
    private String code;
    private String title;
    private final Map<String, String> attributes;
    private final boolean visible;
    private double discount;
    private double margin;
    private TieredRightOfUseBudgetStatus status;

    public TieredRightOfUseBudget(
            String code,
            String title,
            Map<String, String> attributes,
            boolean visible,
            double discount,
            double margin,
            TieredRightOfUseBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.attributes = attributes;
        this.visible = visible;
        this.discount = discount;
        this.margin = margin;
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

    public boolean isVisible() {
        return visible;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public TieredRightOfUseBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(TieredRightOfUseBudgetStatus status) {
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

    public boolean canMoveTo(TieredRightOfUseBudgetStatus next) {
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
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == TieredRightOfUseBudgetStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(TieredRightOfUseBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered right of use budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tiered right of use budget", code);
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

    public double effectiveLoad() {
        return Math.round((margin - discount) * 100.0) / 100.0;
    }

    public TieredRightOfUseBudget copy() {
        return new TieredRightOfUseBudget(code, title, attributes, visible, discount, margin, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
