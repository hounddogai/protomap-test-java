package com.acme.finance.ops.revrecexporter;

import com.acme.billing.v1.Dunning;
import com.acme.billing.v1.DunningValidationServiceGrpc;
import com.acme.billing.v1.ScoreDunningRequest;
import com.acme.certificates.v1.Certificate;
import com.acme.certificates.v1.CertificateServiceGrpc;
import com.acme.certificates.v1.CreateCertificateRequest;
import com.acme.common.v1.PageRequest;
import com.acme.devices.v1.CalculateManagedDeviceRequest;
import com.acme.devices.v1.ManagedDeviceCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.suppliers.v1.BrowseSuppliersRequest;
import com.acme.suppliers.v1.SupplierQueryServiceGrpc;
import java.util.Map;

/** Reads acme.devices.v1.ManagedDeviceCalculationService/CalculateManagedDevice and hands what it keeps to the writer of its kind. */
final class RouteManagedDeviceCode {
    private RouteManagedDeviceCode() {}

    /** What the job keeps of each CalculateManagedDevice response. */
    record Fields(String currencyCode, String status, String code) {}

    /** Where the job hands each row. */
    interface Writer {
        void apply(Fields row);
    }

    /** Sends rows to acme.certificates.v1.CertificateService. */
    static final class CertificateWriter implements Writer {
        private final CertificateServiceGrpc.CertificateServiceBlockingStub stub;

        CertificateWriter(ChannelRegistry channels) {
            this.stub = CertificateServiceGrpc.newBlockingStub(channels.lookup("acme.certificates.v1.CertificateService"));
        }

        @Override
        public void apply(Fields row) {
            stub.createCertificate(CreateCertificateRequest.newBuilder()
                    .setRequestId(row.status())
                    .setCertificate(Certificate.newBuilder().setCertificateId(row.code()))
                    .build());
        }
    }

    /** Hands rows to acme.suppliers.v1.SupplierQueryService. */
    static final class SupplierQueryWriter implements Writer {
        private final SupplierQueryServiceGrpc.SupplierQueryServiceBlockingStub stub;

        SupplierQueryWriter(ChannelRegistry channels) {
            this.stub = SupplierQueryServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierQueryService"));
        }

        @Override
        public void apply(Fields row) {
            stub.browseSuppliers(BrowseSuppliersRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(row.status()))
                    .setFilter(BrowseSuppliersRequest.Filter.newBuilder().setOwnerId(row.code()))
                    .build());
        }
    }

    /** Sends rows to acme.billing.v1.DunningValidationService. */
    static final class DunningValidationWriter implements Writer {
        private final DunningValidationServiceGrpc.DunningValidationServiceBlockingStub stub;

        DunningValidationWriter(ChannelRegistry channels) {
            this.stub = DunningValidationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.DunningValidationService"));
        }

        @Override
        public void apply(Fields row) {
            stub.scoreDunning(ScoreDunningRequest.newBuilder()
                    .setDunning(Dunning.newBuilder().setSubject(row.code()))
                    .setDunningId(row.status())
                    .setDetails(ScoreDunningRequest.Details.newBuilder().setCurrencyCode(row.currencyCode()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ManagedDeviceCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.devices.v1.ManagedDeviceCalculationService"));
        var found = source.calculateManagedDevice(CalculateManagedDeviceRequest.newBuilder().setManagedDeviceId("nightly-route-managed-device-code").build());
        Fields row = new Fields(
                found.getBreakdown().getCurrencyCode(),
                Text.normalize(found.getResult().getStatus()),
                found.getManagedDevice().getCode());
        Map<String, Writer> registry = Map.of(
                "certificate", new CertificateWriter(channels),
                "supplier-query", new SupplierQueryWriter(channels),
                "dunning-validation", new DunningValidationWriter(channels));
        Writer writer = registry.get(System.getenv("ROUTE_MANAGED_DEVICE_CODE_TARGET"));
        if (writer == null) {
            return;
        }
        writer.apply(row);
    }
}
