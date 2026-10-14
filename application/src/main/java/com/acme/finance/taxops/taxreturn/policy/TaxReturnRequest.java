package com.acme.finance.taxops.taxreturn.policy;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a tax return request and its current status. */
public final class TaxReturnRequest {
    private final String code;
    private final String title;
    private final double principal;
    private final String category;
    private final List<String> tags;
    private final int graceDays;
    private final String summary;
    private final String country;
    private final double margin;
    private final int quantity;
    private int version;
    private TaxReturnRequestStatus status;

    public TaxReturnRequest(
            String code,
            String title,
            double principal,
            String category,
            List<String> tags,
            int graceDays,
            String summary,
            String country,
            double margin,
            int quantity,
            int version,
            TaxReturnRequestStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.category = category;
        this.tags = tags;
        this.graceDays = graceDays;
        this.summary = summary;
        this.country = country;
        this.margin = margin;
        this.quantity = quantity;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getCategory() {
        return category;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getSummary() {
        return summary;
    }

    public String getCountry() {
        return country;
    }

    public double getMargin() {
        return margin;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public TaxReturnRequestStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxReturnRequestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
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

    public double weightedExposure() {
        return Math.round((principal + (double) graceDays) * 100.0) / 100.0;
    }

    public TaxReturnRequest copy() {
        return new TaxReturnRequest(
                code,
                title,
                principal,
                category,
                tags,
                graceDays,
                summary,
                country,
                margin,
                quantity,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
