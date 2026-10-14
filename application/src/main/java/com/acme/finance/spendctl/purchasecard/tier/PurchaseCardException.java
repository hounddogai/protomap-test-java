package com.acme.finance.spendctl.purchasecard.tier;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a purchase card exception and its current status. */
public final class PurchaseCardException {
    private String code;
    private final String name;
    private double minimum;
    private final List<String> tags;
    private final boolean archived;
    private PurchaseCardExceptionStatus status;

    public PurchaseCardException(
            String code,
            String name,
            double minimum,
            List<String> tags,
            boolean archived,
            PurchaseCardExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.minimum = minimum;
        this.tags = tags;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isArchived() {
        return archived;
    }

    public PurchaseCardExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardExceptionStatus status) {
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

    public boolean canMoveTo(PurchaseCardExceptionStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PurchaseCardExceptionStatus.READY || next == PurchaseCardExceptionStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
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

    public void moveTo(PurchaseCardExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return minimum;
    }

    public PurchaseCardException copy() {
        return new PurchaseCardException(code, name, minimum, tags, archived, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
