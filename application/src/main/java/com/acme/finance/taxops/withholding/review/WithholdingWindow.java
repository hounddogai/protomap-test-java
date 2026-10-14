package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A withholding window as the withholding team keeps it. */
public final class WithholdingWindow {
    private String code;
    private String title;
    private String checksum;
    private double taxRate;
    private final double principal;
    private final int quantity;
    private final boolean archived;
    private String currency;
    private final String costCenter;
    private final List<String> tags;
    private WithholdingWindowStatus status;

    public WithholdingWindow(
            String code,
            String title,
            String checksum,
            double taxRate,
            double principal,
            int quantity,
            boolean archived,
            String currency,
            String costCenter,
            List<String> tags,
            WithholdingWindowStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.taxRate = taxRate;
        this.principal = principal;
        this.quantity = quantity;
        this.archived = archived;
        this.currency = currency;
        this.costCenter = costCenter;
        this.tags = tags;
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

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public List<String> getTags() {
        return tags;
    }

    public WithholdingWindowStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingWindowStatus status) {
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

    public boolean canMoveTo(WithholdingWindowStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == WithholdingWindowStatus.PENDING;
            }
            case PENDING -> {
                return next == WithholdingWindowStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == WithholdingWindowStatus.SUSPENDED;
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

    public void moveTo(WithholdingWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding window %s cannot move from %s to %s", code, status, next));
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

    public double effectiveTotal() {
        return Math.round(((double) quantity + taxRate) * 100.0) / 100.0;
    }

    public WithholdingWindow copy() {
        return new WithholdingWindow(
                code,
                title,
                checksum,
                taxRate,
                principal,
                quantity,
                archived,
                currency,
                costCenter,
                tags,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
