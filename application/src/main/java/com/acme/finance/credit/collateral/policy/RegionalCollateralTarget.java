package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A regional collateral target. Its code is unique within a tenant. */
public final class RegionalCollateralTarget {
    private String code;
    private String name;
    private String source;
    private final boolean pinned;
    private final String invoiceRef;
    private final List<String> tags;
    private int quantity;
    private RegionalCollateralTargetStatus status;

    public RegionalCollateralTarget(
            String code,
            String name,
            String source,
            boolean pinned,
            String invoiceRef,
            List<String> tags,
            int quantity,
            RegionalCollateralTargetStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.pinned = pinned;
        this.invoiceRef = invoiceRef;
        this.tags = tags;
        this.quantity = quantity;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public RegionalCollateralTargetStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalCollateralTargetStatus status) {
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

    public boolean canMoveTo(RegionalCollateralTargetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == RegionalCollateralTargetStatus.DONE || next == RegionalCollateralTargetStatus.FAILED;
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

    public void moveTo(RegionalCollateralTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional collateral target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "regional collateral target", code);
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

    public RegionalCollateralTarget copy() {
        return new RegionalCollateralTarget(code, name, source, pinned, invoiceRef, tags, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
