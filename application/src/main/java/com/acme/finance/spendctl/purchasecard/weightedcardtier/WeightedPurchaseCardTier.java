package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A weighted purchase card tier. Its code is unique within a tenant. */
public final class WeightedPurchaseCardTier {
    private final String code;
    private final String name;
    private final boolean pinned;
    private final int graceDays;
    private final String country;
    private final int attempts;
    private final String invoiceRef;
    private final List<String> tags;
    private WeightedPurchaseCardTierStatus status;

    public WeightedPurchaseCardTier(
            String code,
            String name,
            boolean pinned,
            int graceDays,
            String country,
            int attempts,
            String invoiceRef,
            List<String> tags,
            WeightedPurchaseCardTierStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.graceDays = graceDays;
        this.country = country;
        this.attempts = attempts;
        this.invoiceRef = invoiceRef;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getCountry() {
        return country;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public List<String> getTags() {
        return tags;
    }

    public WeightedPurchaseCardTierStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPurchaseCardTierStatus status) {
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

    public boolean canMoveTo(WeightedPurchaseCardTierStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == WeightedPurchaseCardTierStatus.READY;
            }
            case READY -> {
                return next == WeightedPurchaseCardTierStatus.DRAINING;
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

    public void moveTo(WeightedPurchaseCardTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted purchase card tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netVolume() {
        return Math.round(((double) attempts - (double) graceDays) * 100.0) / 100.0;
    }

    public WeightedPurchaseCardTier copy() {
        return new WeightedPurchaseCardTier(code, name, pinned, graceDays, country, attempts, invoiceRef, tags, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
