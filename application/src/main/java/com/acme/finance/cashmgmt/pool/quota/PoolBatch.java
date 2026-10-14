package com.acme.finance.cashmgmt.pool.quota;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A pool batch as the pool team keeps it. */
public final class PoolBatch {
    private String code;
    private final String label;
    private final String phone;
    private int revision;
    private String description;
    private final List<String> tags;
    private final String invoiceRef;
    private final String summary;
    private int version;
    private PoolBatchStatus status;

    public PoolBatch(
            String code,
            String label,
            String phone,
            int revision,
            String description,
            List<String> tags,
            String invoiceRef,
            String summary,
            int version,
            PoolBatchStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.revision = revision;
        this.description = description;
        this.tags = tags;
        this.invoiceRef = invoiceRef;
        this.summary = summary;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getPhone() {
        return phone;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getSummary() {
        return summary;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public PoolBatchStatus getStatus() {
        return status;
    }

    public void setStatus(PoolBatchStatus status) {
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

    public boolean canMoveTo(PoolBatchStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PoolBatchStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == PoolBatchStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PoolBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedTotal() {
        return Math.round(((double) version - (double) revision) * 100.0) / 100.0;
    }

    public PoolBatch copy() {
        return new PoolBatch(code, label, phone, revision, description, tags, invoiceRef, summary, version, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
