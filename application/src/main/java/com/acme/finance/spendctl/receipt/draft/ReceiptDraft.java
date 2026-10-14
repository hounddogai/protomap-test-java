package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One receipt draft, with what the planners need to act on it. */
public final class ReceiptDraft {
    private final String code;
    private final String name;
    private final String invoiceRef;
    private final double approvalLimit;
    private final String country;
    private final String externalRef;
    private final double discount;
    private final String region;
    private final int retries;
    private final List<String> tags;
    private ReceiptDraftStatus status;

    public ReceiptDraft(
            String code,
            String name,
            String invoiceRef,
            double approvalLimit,
            String country,
            String externalRef,
            double discount,
            String region,
            int retries,
            List<String> tags,
            ReceiptDraftStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.approvalLimit = approvalLimit;
        this.country = country;
        this.externalRef = externalRef;
        this.discount = discount;
        this.region = region;
        this.retries = retries;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getCountry() {
        return country;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getDiscount() {
        return discount;
    }

    public String getRegion() {
        return region;
    }

    public int getRetries() {
        return retries;
    }

    public List<String> getTags() {
        return tags;
    }

    public ReceiptDraftStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReceiptDraftStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == ReceiptDraftStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReceiptDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedTotal() {
        return Math.round((discount - approvalLimit) * 100.0) / 100.0;
    }

    public ReceiptDraft copy() {
        return new ReceiptDraft(
                code,
                name,
                invoiceRef,
                approvalLimit,
                country,
                externalRef,
                discount,
                region,
                retries,
                tags,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
