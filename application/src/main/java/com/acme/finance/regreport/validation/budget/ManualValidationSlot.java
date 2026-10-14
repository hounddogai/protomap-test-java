package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A manual validation slot. Its code is unique within a tenant. */
public final class ManualValidationSlot {
    private final String code;
    private final String title;
    private final double rate;
    private String source;
    private final int quantity;
    private final String externalRef;
    private final int capacity;
    private final boolean visible;
    private final double maximum;
    private final List<String> tags;
    private ManualValidationSlotStatus status;

    public ManualValidationSlot(
            String code,
            String title,
            double rate,
            String source,
            int quantity,
            String externalRef,
            int capacity,
            boolean visible,
            double maximum,
            List<String> tags,
            ManualValidationSlotStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.source = source;
        this.quantity = quantity;
        this.externalRef = externalRef;
        this.capacity = capacity;
        this.visible = visible;
        this.maximum = maximum;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRate() {
        return rate;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getMaximum() {
        return maximum;
    }

    public List<String> getTags() {
        return tags;
    }

    public ManualValidationSlotStatus getStatus() {
        return status;
    }

    public void setStatus(ManualValidationSlotStatus status) {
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

    public boolean canMoveTo(ManualValidationSlotStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ManualValidationSlotStatus.IN_REVIEW || next == ManualValidationSlotStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ManualValidationSlotStatus.REOPENED;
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

    public void moveTo(ManualValidationSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual validation slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedVolume() {
        return Math.round(rate * (double) capacity * 100.0) / 100.0;
    }

    public ManualValidationSlot copy() {
        return new ManualValidationSlot(
                code,
                title,
                rate,
                source,
                quantity,
                externalRef,
                capacity,
                visible,
                maximum,
                tags,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
