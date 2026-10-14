package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a pending standalone price tier and its current status. */
public final class PendingStandalonePriceTier {
    private final String code;
    private final String title;
    private final List<String> tags;
    private String category;
    private final String currency;
    private final String counterparty;
    private final String summary;
    private final String entityCode;
    private final String locale;
    private final int quantity;
    private PendingStandalonePriceTierStatus status;

    public PendingStandalonePriceTier(
            String code,
            String title,
            List<String> tags,
            String category,
            String currency,
            String counterparty,
            String summary,
            String entityCode,
            String locale,
            int quantity,
            PendingStandalonePriceTierStatus status) {
        this.code = code;
        this.title = title;
        this.tags = tags;
        this.category = category;
        this.currency = currency;
        this.counterparty = counterparty;
        this.summary = summary;
        this.entityCode = entityCode;
        this.locale = locale;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCurrency() {
        return currency;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getSummary() {
        return summary;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getLocale() {
        return locale;
    }

    public int getQuantity() {
        return quantity;
    }

    public PendingStandalonePriceTierStatus getStatus() {
        return status;
    }

    public void setStatus(PendingStandalonePriceTierStatus status) {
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

    public boolean canMoveTo(PendingStandalonePriceTierStatus next) {
        switch (status) {
            case NEW -> {
                return next == PendingStandalonePriceTierStatus.DONE || next == PendingStandalonePriceTierStatus.FAILED;
            }
            case QUEUED -> {
                return next == PendingStandalonePriceTierStatus.DONE;
            }
            case RUNNING -> {
                return next == PendingStandalonePriceTierStatus.DONE || next == PendingStandalonePriceTierStatus.FAILED;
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

    public void moveTo(PendingStandalonePriceTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending standalone price tier %s cannot move from %s to %s", code, status, next));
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

    public double measuredValue() {
        return (double) quantity;
    }

    public PendingStandalonePriceTier copy() {
        return new PendingStandalonePriceTier(
                code,
                title,
                tags,
                category,
                currency,
                counterparty,
                summary,
                entityCode,
                locale,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
