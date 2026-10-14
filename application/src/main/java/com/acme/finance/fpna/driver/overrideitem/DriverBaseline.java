package com.acme.finance.fpna.driver.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A driver baseline. Its code is unique within a tenant. */
public final class DriverBaseline {
    private String code;
    private String title;
    private final List<String> tags;
    private final String notes;
    private int limit;
    private final int quantity;
    private final boolean visible;
    private final String summary;
    private final double discount;
    private final String name;
    private DriverBaselineStatus status;

    public DriverBaseline(
            String code,
            String title,
            List<String> tags,
            String notes,
            int limit,
            int quantity,
            boolean visible,
            String summary,
            double discount,
            String name,
            DriverBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.tags = tags;
        this.notes = notes;
        this.limit = limit;
        this.quantity = quantity;
        this.visible = visible;
        this.summary = summary;
        this.discount = discount;
        this.name = name;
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

    public List<String> getTags() {
        return tags;
    }

    public String getNotes() {
        return notes;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getSummary() {
        return summary;
    }

    public double getDiscount() {
        return discount;
    }

    public String getName() {
        return name;
    }

    public DriverBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(DriverBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DriverBaselineStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == DriverBaselineStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DriverBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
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

    public double projectedValue() {
        return Math.round((double) limit * discount * 100.0) / 100.0;
    }

    public DriverBaseline copy() {
        return new DriverBaseline(code, title, tags, notes, limit, quantity, visible, summary, discount, name, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
